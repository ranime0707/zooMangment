package tn.esprit.gestionzoo.entities;

import tn.esprit.gestionzoo.entities.ZooFullException;
import tn.esprit.gestionzoo.entities.InvalidAgeException;
public class ZooFullException extends Exception {
    public ZooFullException(String message) {
        super(message);
    }
}

