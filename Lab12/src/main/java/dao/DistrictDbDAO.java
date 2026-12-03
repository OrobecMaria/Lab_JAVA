package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import domain.Area;
import domain.District;
import exception.DAOException;

/**
 * Класс реализации функций взаимодействия с БД для таблицы districts
 */
public class DistrictDbDAO implements RepositoryDAO<District> {

    private static final String SELECT_ALL =
            "SELECT id, name, area, admincenter, head, areaid FROM districts ORDER BY name ASC";
    private static final String SELECT_BY_ID =
            "SELECT id, name, area, admincenter, head, areaid FROM districts WHERE id=?";
    private static final String INSERT =
            "INSERT INTO districts(name, area, admincenter, head, areaid) VALUES(?,?,?,?,?)";
    private static final String UPDATE =
            "UPDATE districts SET name=?, area=?, admincenter=?, head=?, areaid=? WHERE id=?";
    private static final String DELETE =
            "DELETE FROM districts WHERE id=?";

    private ConnectionBuilder builder = new DbConnectionBuilder();
    private AreaDbDAO areaDao = new AreaDbDAO();

    private Connection getConnection() throws SQLException {
        return builder.getConnection();
    }

    @Override
    public Long insert(District district) throws DAOException {
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(INSERT, new String[]{"id"})) {
            pst.setString(1, district.getName());
            pst.setDouble(2, district.getArea());
            pst.setString(3, district.getAdminCenter());
            pst.setString(4, district.getHead());
            pst.setLong(5, district.getIdArea());
            pst.executeUpdate();
            ResultSet gk = pst.getGeneratedKeys();
            Long id = -1L;
            if (gk.next()) {
                id = gk.getLong("id");
            }
            gk.close();
            return id;
        } catch (Exception e) {
            throw new DAOException(e);
        }
    }

    @Override
    public void update(District district) throws DAOException {
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(UPDATE)) {
            pst.setString(1, district.getName());
            pst.setDouble(2, district.getArea());
            pst.setString(3, district.getAdminCenter());
            pst.setString(4, district.getHead());
            pst.setLong(5, district.getIdArea());
            pst.setLong(6, district.getId());
            pst.executeUpdate();
        } catch (Exception e) {
            throw new DAOException(e);
        }
    }

    @Override
    public void delete(Long id) throws DAOException {
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(DELETE)) {
            pst.setLong(1, id);
            pst.executeUpdate();
        } catch (Exception e) {
            throw new DAOException(e);
        }
    }

    @Override
    public District findById(Long id) throws DAOException {
        District district = null;
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(SELECT_BY_ID)) {
            pst.setLong(1, id);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                district = fillDistrict(rs);
            }
            rs.close();
        } catch (Exception e) {
            throw new DAOException(e);
        }
        return district;
    }

    @Override
    public List<District> findAll() throws DAOException {
        List<District> list = new LinkedList<>();
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(SELECT_ALL);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                list.add(fillDistrict(rs));
            }
            rs.close();
        } catch (Exception e) {
            throw new DAOException(e);
        }
        return list;
    }

    private District fillDistrict(ResultSet rs) throws SQLException, DAOException {
        Long idArea = rs.getLong("areaid");
        District district = new District();
        district.setId(rs.getLong("id"));
        district.setName(rs.getString("name"));
        district.setArea(rs.getDouble("area"));
        district.setAdminCenter(rs.getString("admincenter"));
        district.setHead(rs.getString("head"));
        district.setIdArea(idArea);
        // Заполняем навигационное свойство parentArea
        district.setParentArea(areaDao.findById(idArea));
        return district;
    }
}