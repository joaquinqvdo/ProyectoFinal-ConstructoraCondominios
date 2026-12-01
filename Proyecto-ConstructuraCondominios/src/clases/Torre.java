package clases;

public class Torre {
    private String codigo;
    private PartidaObra[] partidas;

    public Torre(String codigo) {
        this.codigo = codigo;
        partidas = new PartidaObra[4];
        partidas[0] = new PartidaObra("Estructuras", 30, 0);
        partidas[1] = new PartidaObra("Albañilería", 25, 0);
        partidas[2] = new PartidaObra("Instalaciones", 20, 0);
        partidas[3] = new PartidaObra("Acabados", 25, 0);
    }

    public String getCodigo() { return codigo; }
    public PartidaObra[] getPartidas() { return partidas; }

    public PartidaObra buscarPartida(String nombre) {
        for (int i = 0; i < partidas.length; i++) {
            if (partidas[i].getNombre().equalsIgnoreCase(nombre)) return partidas[i];
        }
        return null;
    }

    public double calcularAvancePonderado() {
        double avance = 0;
        for (int i = 0; i < partidas.length; i++) {
            avance += partidas[i].getPorcentaje() * partidas[i].getPeso() / 100.0;
        }
        return avance;
    }
}
