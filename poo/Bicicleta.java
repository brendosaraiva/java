package poo;

class Bicicleta {
    private String modelo;
    private double preco;
    private int velocidade;

    public void acelerar (int kmph) {
        velocidade =+ kmph;
    }

    public void frear () {
        if (velocidade > 0)
        velocidade = velocidade - 1;
    }

    public int consultarVelocidade () {
        return velocidade;
    }
}
