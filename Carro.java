package fag.objetos;

public class Carro {

	
		   private String modelo;
		   private int velocidade = 0;
		   
		   public Carro() {
			   
		   }
		   public Carro(String modelo, int velocidade){
			   
			   setModelo(modelo);
			   setVelocidade(0);
		   }
			   
			   public String getModelo() {
				   return this.modelo;
				   
			   }
			   
			   public void setModelo(String modelo) {
				   if(modelo != null && !modelo.isBlank()) {
					   this.modelo = modelo;
				   }
			   }
			   
			   public int getVelocidade() {
				   return this.velocidade;
			   }
			   
			   public void setVelocidade(int velocidade) {
				   if (velocidade >= 0 && velocidade <= 240) {
					    this.velocidade = velocidade; 
				   }
				   
			   }
			   
			   public void acelera(int deltaA) {
				   if(deltaA >= 0) {
					   velocidade += deltaA;
				   }
				   else {
					   System.out.println("Velocidade deve ser maior que 0.");
				   }
			   }
			   
			   
			   public void freiar(int deltaF) {
				   if (deltaF >= 0) {
					   velocidade -= deltaF;
				   }
				   else {
					   System.out.println("Valor de frenagem deve ser maior que 0.");
				   }
				   if(velocidade < 0) {
					   velocidade = 0;
				   }
			   }
               
             public static Carro campeao(Carro carro1, Carro carro2) {
               if (carro1.getVelocidade() > carro2.getVelocidade()) {
                   return carro1;
               } else if (carro2.getVelocidade() > carro1.getVelocidade()) {
                   return carro2;
               } else {
                   return null; 
               }
    }
}

			   
		   
		   

		   


