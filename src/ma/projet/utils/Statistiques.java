package ma.projet.utils;

public class Statistiques {

    public static double moyenne(double... valeurs) {
        if (valeurs == null || valeurs.length == 0) {
            return 0;
        }
        double somme = 0;
        for (double v : valeurs) {
            somme += v;
        }
        return somme / valeurs.length;
    }

    public static double maximum(double[] valeurs) {
        if (valeurs == null || valeurs.length == 0) {
            throw new IllegalArgumentException("Le tableau est vide");
        }
        double max = valeurs[0];
        for (int i = 1; i < valeurs.length; i++) {
            if (valeurs[i] > max) {
                max = valeurs[i];
            }
        }
        return max;
    }


    public static double[] sommeLignes(double[][] matrice) {
        double[] sommes = new double[matrice.length];
        for (int i = 0; i < matrice.length; i++) {
            for (int j = 0; j < matrice[i].length; j++) {
                sommes[i] += matrice[i][j];
            }
        }
        return sommes;
    }

    public static double maxSubarraySum(double[] valeurs) {
        if (valeurs == null || valeurs.length == 0) {
            throw new IllegalArgumentException("Le tableau est vide");
        }
        double maxActuelle = valeurs[0];
        double maxReel = valeurs[0];
        for (int i = 1; i < valeurs.length; i++) {
            maxActuelle = Math.max(valeurs[i], maxActuelle + valeurs[i]);
            maxReel= Math.max(maxReel, maxActuelle);
        }
        return maxReel;
    }
}
