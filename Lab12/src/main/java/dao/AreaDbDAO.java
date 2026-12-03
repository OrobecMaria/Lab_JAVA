package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import domain.Area;
import exception.DAOException;

/**
 * Класс реализации функций взаимодействия с БД для таблицы areas
 */
public class AreaDbDAO implements RepositoryDAO<Area> {

    private static final String SELECT_ALL =
            "SELECT id, name, area, admincenter, head FROM areas ORDER BY name ASC";
    private static final String SELECT_BY_ID =
            "SELECT id, name, area, admincenter, head FROM areas WHERE id=?";
    private static final String INSERT =
            "INSERT INTO areas(name, area, admincenter, head) VALUES(?,?,?,?)";
    private static final String UPDATE =
            "UPDATE areas SET name=?, area=?, admincenter=?, head=? WHERE id=?";
    private static final String DELETE =
            "DELETE FROM areas WHERE id=?";

    private ConnectionBuilder builder = new DbConnectionBuilder();

    private Connection getConnection() throws SQLException {
        return builder.getConnection();
    }

    @Override
    public Long insert(Area area) throws DAOException {
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(INSERT, new String[]{"id"})) {
            pst.setString(1, area.getName());
            pst.setDouble(2, area.getArea());
            pst.setString(3, area.getAdminCenter());
            pst.setString(4, area.getHead());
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
    public void update(Area area) throws DAOException {
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(UPDATE)) {
            pst.setString(1, area.getName());
            pst.setDouble(2, area.getArea());
            pst.setString(3, area.getAdminCenter());
            pst.setString(4, area.getHead());
            pst.setLong(5, area.getId());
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
    public Area findById(Long id) throws DAOException {
        Area area = null;
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(SELECT_BY_ID)) {
            pst.setLong(1, id);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                area = fillArea(rs);
            }
            rs.close();
        } catch (Exception e) {
            throw new DAOException(e);
        }
        return area;
    }

    @Override
    public List<Area> findAll() throws DAOException {
        List<Area> list = new LinkedList<>();
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(SELECT_ALL);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                list.add(fillArea(rs));
            }
            rs.close();
        } catch (Exception e) {
            throw new DAOException(e);
        }
        return list;
    }

    private Area fillArea(ResultSet rs) throws SQLException {
        Area area = new Area();
        area.setId(rs.getLong("id"));
        area.setName(rs.getString("name"));
        area.setArea(rs.getDouble("area"));
        area.setAdminCenter(rs.getString("admincenter"));
        area.setHead(rs.getString("head"));
        return area;
    }

    /**
     * Поиск области по id в списке (не входит в интерфейс)
     */
    public Area findById(Long id, List<Area> areas) {
        if (areas != null) {
            for (Area a : areas) {
                if (a.getId().equals(id)) {
                    return a;
                }
            }
        }
        return null;
    }
}