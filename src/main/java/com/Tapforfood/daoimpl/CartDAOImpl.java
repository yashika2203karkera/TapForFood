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

	    String cartSql = "SELECT cart_id FROM cart WHERE user_id=?";

	    try (
	        Connection con = DBConnection.getConnection();
	        PreparedStatement cartPs = con.prepareStatement(cartSql);
	    ) {

	        System.out.println("User ID = " + userId);

	        cartPs.setInt(1, userId);

	        ResultSet cartRs = cartPs.executeQuery();

	        if (!cartRs.next()) {
	            System.out.println("No cart found!");
	            return false;
	        }

	        int cartId = cartRs.getInt("cart_id");

	        System.out.println("Cart ID = " + cartId);

	        String checkSql = "SELECT quantity FROM cart_items WHERE cart_id=? AND item_id=?";

	        PreparedStatement checkPs = con.prepareStatement(checkSql);

	        checkPs.setInt(1, cartId);
	        checkPs.setInt(2, menuItemId);

	        ResultSet rs = checkPs.executeQuery();

	        if (rs.next()) {

	            System.out.println("Item already exists. Updating...");

	            String updateSql =
	                    "UPDATE cart_items SET quantity=quantity+? WHERE cart_id=? AND item_id=?";

	            PreparedStatement updatePs = con.prepareStatement(updateSql);

	            updatePs.setInt(1, quantity);
	            updatePs.setInt(2, cartId);
	            updatePs.setInt(3, menuItemId);

	            int rows = updatePs.executeUpdate();

	            System.out.println("Updated Rows = " + rows);

	            return rows > 0;

	        } else {

	            System.out.println("Inserting new item...");

	            String insertSql =
	                    "INSERT INTO cart_items(cart_id,item_id,quantity) VALUES(?,?,?)";

	            PreparedStatement insertPs = con.prepareStatement(insertSql);

	            insertPs.setInt(1, cartId);
	            insertPs.setInt(2, menuItemId);
	            insertPs.setInt(3, quantity);

	            int rows = insertPs.executeUpdate();

	            System.out.println("Inserted Rows = " + rows);

	            return rows > 0;
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return false;
	}

    @Override
    public List<CartItem> getCartItems(int userId) {

        List<CartItem> list = new ArrayList<>();

        String cartSql = "SELECT cart_id FROM cart WHERE user_id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement cartPs = con.prepareStatement(cartSql);
        ) {

            cartPs.setInt(1, userId);

            ResultSet cartRs = cartPs.executeQuery();

            if (!cartRs.next()) {
                return list;
            }

            int cartId = cartRs.getInt("cart_id");

            String sql = "SELECT c.cart_item_id,c.cart_id,c.item_id,c.quantity,"
                    + "m.name,m.price "
                    + "FROM cart_items c "
                    + "JOIN menu m ON c.item_id=m.menu_item_id "
                    + "WHERE c.cart_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, cartId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                CartItem item = new CartItem();

                item.setCartItemId(rs.getInt("cart_item_id"));
                item.setCartId(rs.getInt("cart_id"));
                int menuId = rs.getInt("item_id");

                item.setItemId(rs.getInt("item_id"));
                item.setMenuItemId(rs.getInt("item_id"));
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

        try (
            Connection con = DBConnection.getConnection();
        ) {

            // Get cart_id using user_id
            String cartSql = "SELECT cart_id FROM cart WHERE user_id=?";

            PreparedStatement cartPs = con.prepareStatement(cartSql);
            cartPs.setInt(1, userId);

            ResultSet cartRs = cartPs.executeQuery();

            if (!cartRs.next()) {
                return 0;
            }

            int cartId = cartRs.getInt("cart_id");

            // Calculate total using cart_id
            String totalSql =
                    "SELECT SUM(m.price * c.quantity) AS total " +
                    "FROM cart_items c " +
                    "JOIN menu m ON c.item_id = m.menu_item_id " +
                    "WHERE c.cart_id=?";

            PreparedStatement totalPs = con.prepareStatement(totalSql);

            totalPs.setInt(1, cartId);

            ResultSet rs = totalPs.executeQuery();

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

        String cartSql = "SELECT cart_id FROM cart WHERE user_id=?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement cartPs = con.prepareStatement(cartSql);
        ) {

            cartPs.setInt(1, userId);
            ResultSet rs = cartPs.executeQuery();

            if (!rs.next()) {
                return false;
            }

            int cartId = rs.getInt("cart_id");

            String sql = "DELETE FROM cart_items WHERE cart_id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, cartId);

            int rows = ps.executeUpdate();

            System.out.println("Deleting Cart ID = " + cartId);
            System.out.println("Rows Deleted = " + rows);

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}