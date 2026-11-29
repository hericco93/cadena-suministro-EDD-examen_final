package graph;

import model.UbicacionRed;

public class Edge {
    private UbicacionRed destino;
    private double distanciaKm;

    public Edge(UbicacionRed destino, double distanciaKm) {
        this.destino = destino;
        this.distanciaKm = distanciaKm;
    }

    public UbicacionRed getDestino() {
        return destino;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    public void setDistanciaKm(double distanciaKm) {
        this.distanciaKm = distanciaKm;
    }

    @Override
    public String toString() {
        return "-> " + destino.getNombre() + " [" + destino.getId() + "] (" + distanciaKm + " km)";
    }
}