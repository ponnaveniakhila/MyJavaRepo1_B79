package com.daoimp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import com.connections.ConnetionEst;
import com.dao.Dao;
import com.model.Vehicle;

public class Repo implements Dao {

	@Override
	public void Retrive() {
		Connection con = null;
		try {
			con = ConnetionEst.giveConnection();
			Statement st = con.createStatement();

			ResultSet rs = st.executeQuery("select * from Vehicle");
			while (rs.next()) {
				System.out.println(rs.getInt("vehicle_id"));
				System.out.println(rs.getString("vehicle_brand"));
				System.out.println(rs.getString("vehicle_model"));
				System.out.println(rs.getString("vehicle_number"));
				System.out.println(rs.getString("vehicle_type"));
			}
			con.close();
			st.close();
			rs.close();

		} catch (Exception e) {
			System.out.println(e);
		}

	}

	@Override
	public void insert(Vehicle v) {

		try {
			Connection con = ConnetionEst.giveConnection();
			PreparedStatement ps = con.prepareStatement("insert into Vehicle values (?,?,?,?,?)");

			ps.setString(2, v.getVehicle_brand());
			ps.setString(3, v.getVehicle_modal());
			ps.setString(4, v.getVehicle_number());
			ps.setString(5, v.getVehicle_type());
			ps.setInt(1, v.getVehicle_id());

			int result = ps.executeUpdate();
			if (result > 0) {
				System.out.println(result + ": rows printed");
			} else {
				System.out.println("something went wrong");
			}

			con.close();
			ps.close();
		} catch (Exception e) {
			System.out.println(e);
		}

	}

	@Override
	public void updateById(int Vehicle_id, Vehicle v) {
		try {
			Connection con = ConnetionEst.giveConnection();
			PreparedStatement ps = con.prepareStatement(
					"update   Vehilce  set Vehicle_brand=?, Vehicle_model=?, Vehicle_number=?, Vehicle_type=? where Vehicle_id=?");
			ps.setString(2, v.getVehicle_brand());
			ps.setString(3, v.getVehicle_modal());
			ps.setString(4, v.getVehicle_number());
			ps.setString(5, v.getVehicle_type());
			ps.setInt(1, Vehicle_id);
			int result = ps.executeUpdate();
			if (result > 0) {
				System.out.println(result + " :rows inserted");
			} else {
				System.out.println("somethind wentwrong");
			}
			con.close();
			ps.close();

		} catch (Exception e) {
			e.printStackTrace();

		}

	}

	@Override
	public void delete(int vehicle_id) {
		try {
			Connection con = ConnetionEst.giveConnection();
			PreparedStatement ps = con.prepareStatement("delete from Vehicle where Vehicle_id=?");
			ps.setInt(1, vehicle_id);
			int result = ps.executeUpdate();
			if (result > 0) {
				System.out.println(result + " : rows deleted");
			}

			else {
				System.out.println("something went wrong");
			}
			con.close();
			ps.close();

		} catch (Exception e) {

		}

	}

}
