package ma.projet.exceptions;

public class VehiculeIndisponibleException extends Exception {

	private static final long serialVersionUID = 1L;

	public VehiculeIndisponibleException(String message) {
        super(message);
    }
}
