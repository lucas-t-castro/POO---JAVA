public class RodarCarro {
    public static void main(String[] args){
         Carro carro1 = new Carro();

         carro1.setCor("Preto");
         carro1.setModelo("Volkswagem Virtus");
         carro1.setCapacidadeTanque(52);

        System.out.println((carro1.getCor()));
        System.out.println((carro1.getMoldelo()));
        System.out.println((carro1.getCapacidadeTanque()));
        System.out.println((carro1.getValorCombustivel(3.75)));

        Carro carro2 = new Carro("Cinza", "Chevrolet Cruze LTZ", 64);

        System.out.println((carro2.getCor()));
        System.out.println((carro2.getMoldelo()));
        System.out.println((carro2.getCapacidadeTanque()));
        System.out.println((carro2.getValorCombustivel(6.40)));
    }
}
