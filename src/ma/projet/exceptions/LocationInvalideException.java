package ma.projet.exceptions;

import ma.projet.entities.Client;
import ma.projet.entities.Location;
import ma.projet.entities.Vehicule;

public class LocationInvalideException Extends Exception {

    public Location louer(Client client, Vehicule vehicule, int nbJours)
            throws VehiculeIndisponibleException, LocationInvalideException {
        if (client == null || vehicule == null) {
            throw new LocationInvalideException();
        }

        if (nbJours <= 0) {
            throw new LocationInvalideException();
        }
        if (vehicule.getTarifJournalier() <= 0) {
            throw new LocationInvalideException();
        }
        if (!vehicule.isDisponible()) {
            throw new VehiculeIndisponibleException(
                "Le véhicule " + vehicule.getImmatriculation() + " n'est pas disponible.");
        }

        
        vehicule.setDisponible(false);
        return new Location(client, vehicule, nbJours);
    }

    
    public void retourner(Vehicule vehicule) {
        if (vehicule != null) {
            vehicule.setDisponible(true);
        }
    }
}
