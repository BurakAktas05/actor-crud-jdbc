package dao;

import db.DbHelper;
import model.Actor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ActorDao {
    private final DbHelper helper = new DbHelper();

    public int insertActor(String firstName, String lastName) throws SQLException {
        String sql = "INSERT INTO actor(first_name, last_name) VALUES (?, ?)";

        try (Connection conn = helper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, firstName);
            ps.setString(2, lastName);
            return ps.executeUpdate();
        }
    }

    public int updateActor(int actorId, String firstName, String lastName) throws SQLException {
        String sql = "UPDATE actor SET first_name = ?, last_name = ? WHERE actor_id = ?";

        try (Connection conn = helper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, firstName);
            ps.setString(2, lastName);
            ps.setInt(3, actorId);
            return ps.executeUpdate();
        }
    }

    public int deleteActor(int actorId) throws SQLException {
        String sql = "DELETE FROM actor WHERE actor_id = ?";

        try (Connection conn = helper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, actorId);
            return ps.executeUpdate();
        }
    }

    public List<Actor> listActors(int limit) throws SQLException {
        String sql = "SELECT actor_id, first_name, last_name FROM actor ORDER BY actor_id LIMIT ?";

        List<Actor> list = new ArrayList<>();

        try (Connection conn = helper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, limit);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Actor(
                            rs.getInt("actor_id"),
                            rs.getString("first_name"),
                            rs.getString("last_name")
                    ));
                }
            }
        }
        return list;
    }
}
