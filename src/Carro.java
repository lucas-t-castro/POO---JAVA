class Carro {
    String cor;
    String modelo;
    int capacidadeTanque;

    Carro(){}

    Carro(String cor, String modelo, int capacidadeTanque){
        this.modelo = modelo;
        this.cor = cor;
        this.capacidadeTanque = capacidadeTanque;
    }

    void setCor (String cor){
        this.cor = cor;
    }

    String getCor(){
        return cor;
    }

    void setModelo (String modelo){
        this.modelo = modelo;
    }

    String getMoldelo(){
        return modelo;
    }

    void setCapacidadeTanque (int capacidadeTanque){
        this.capacidadeTanque = capacidadeTanque;
    }

    int getCapacidadeTanque (){
        return capacidadeTanque;
    }

    double getValorCombustivel (double Valorgasolina){
        return capacidadeTanque * Valorgasolina;
    }
}