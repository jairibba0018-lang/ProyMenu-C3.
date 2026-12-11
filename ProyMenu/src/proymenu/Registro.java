/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proymenu;

/**
 *
 * @author jairi
 */
public class Registro implements Comparable<Registro> {

    String Ced;
    String Nom;
    String Cor;
    String Carr;
    String Par;
    String Tel;
    
     public Registro(String Ced, String Nom, String Cor, String Carr, String Par, String Tel) {
        this.Ced = Ced;
        this.Nom = Nom;
        this.Cor = Cor;
        this.Carr = Carr;
        this.Par = Par;
        this.Tel = Tel;
    }

    public String getCed() {
        return Ced;
    }

    public String getNom() {
        return Nom;
    }

    public String getCor() {
        return Cor;
    }

    public String getCarr() {
        return Carr;
    }

    public String getPar() {
        return Par;
    }

    public String getTel() {
        return Tel;
    }

    public void setCed(String Ced) {
        this.Ced = Ced;
    }

    public void setNom(String Nom) {
        this.Nom = Nom;
    }

    public void setCor(String Cor) {
        this.Cor = Cor;
    }

    public void setCarr(String Carr) {
        this.Carr = Carr;
    }

    public void setPar(String Par) {
        this.Par = Par;
    }

    public void setTel(String Tel) {
        this.Tel = Tel;
    }
    
    @Override
    public int compareTo(Registro o) {
        if (this.Ced == null) {
            return -1;
        }
        if (o == null || o.Ced == null) {
            return 1;
        }
        return this.Ced.compareToIgnoreCase(o.Ced);
    }
    }

   
    





