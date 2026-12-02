package ma.projet.dao;

import java.util.List;

public class IDao<T>{
	boolean create(T objet) {
		return false;
	}
	T findById(int id) {
		return null;
	}
	List<T> findAll() {
		return null;
	}
	boolean update(T objet) {
		return false;
	}
	boolean delete(int id) {
		return false;
	}

}
