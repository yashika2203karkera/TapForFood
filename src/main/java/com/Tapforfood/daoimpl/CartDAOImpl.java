package com.Tapforfood.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.Tapforfood.dao.CartDAO;
import com.Tapforfood.model.CartItem;
import com.Tapforfood.util.DBConnection;

public class CartDAOImpl implements CartDAO {

	@Override
	public boolean addToCart(int userId, int menuItemId, int quantity) {

	    String checkSql = "SELECT quantity FROM cart_items WHERE cart_id=? AND item_id=?";
	    String updateSql = "UPDATE cart_items SET quantity = quantity + ? WHERE cart_id=? AND item_id=?";
	    String insertSql = "INSERT INTO cart_items(cart_id, item_id, quantity) VALUES(?,?,?)";

	    try (
	            Connection con = DBConnection.getConnection();
	    ) {

	        // Check if item already exists in cart
	        PreparedStatement checkPs = con.prepareStatement(checkSql);
	        checkPs.setInt(1, userId);
	        checkPs.setInt(2, menuItemId);

	        ResultSet rs = checkPs.executeQuery();

	        if (rs.next()) {

	            // Item exists -> Increase quantity
	            PreparedStatement updatePs = con.prepareStatement(updateSql);
	            updatePs.setInt(1, quantity);
	            updatePs.setInt(2, userId);
	            updatePs.setInt(3, menuItemId);

	            return updatePs.executeUpdate() > 0;

	        } else {

	            // Item doesn't exist -> Insert new row
	            PreparedStatement insertPs = con.prepareStatement(insertSql);
	            insertPs.setInt(1, userId);
	            insertPs.setInt(2, menuItemId);
	            insertPs.setInt(3, quantity);

	            return insertPs.executeUpdate() > 0;
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return false;
	}

    @Override
    public List<CartItem> getCartItems(int userId) {

        List<CartItem> list = new ArrayList<>();

        String sql = "SELECT c.cart_item_id, c.cart_id, c.item_id, c.quantity, "
                   + "m.name, m.price "
                   + "FROM cart_items c "
                   + "JOIN menu m ON c.item_id = m.menu_item_id "
                   + "WHERE c.cart_id = ?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
        ) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                CartItem item = new CartItem();

                item.setCartItemId(rs.getInt("cart_item_id"));
                item.setCartId(rs.getInt("cart_id"));
                item.setItemId(rs.getInt("item_id"));
                item.setItemName(rs.getString("name"));
                item.setPrice(rs.getDouble("price"));
                item.setQuantity(rs.getInt("quantity"));

                list.add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public boolean updateQuantity(int cartItemId, int quantity) {

        String sql = "UPDATE cart_items SET quantity=? WHERE cart_item_id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
        ) {

            ps.setInt(1, quantity);
            ps.setInt(2, cartItemId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean removeItem(int cartItemId) {

        String sql = "DELETE FROM cart_items WHERE cart_item_id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
        ) {

            ps.setInt(1, cartItemId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public double getCartTotal(int userId) {

        double total = 0;

        String sql = "SELECT SUM(m.price * c.quantity) AS total "
                   + "FROM cart_items c "
                   + "JOIN menu m ON c.item_id = m.menu_item_id "
                   + "WHERE c.cart_id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
        ) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                total = rs.getDouble("total");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return total;
    }

    @Override
    public boolean clearCart(int userId) {

        String sql = "DELETE FROM cart_items WHERE cart_id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
        ) {

            ps.setInt(1, userId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}