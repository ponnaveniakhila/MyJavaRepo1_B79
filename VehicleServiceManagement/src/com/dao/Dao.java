package com.dao;

import com.model.Vehicle;

public interface Dao {
	void insert(Vehicle v);
	void Retrive();
	void updateById(int Vehicle_id, Vehicle v);
	void delete(int vehicle_id);

}