import  java.io.*;

public class Produtos {
  private int id;
  private String produto, categoria;
  private double valor;

  public void setProduto(String produto) {
    this.produto = produto;
  }
    
  
  public String getProduto() {
    return this.produto;
  }

  public void setId(int id) {
    this.id = id;
  }
  public int getId() {
    return this.id;
  }
  
  public void setCategoria(String categoria) {
    this.categoria = categoria;
  }
   public String getCategoria() {
     return this.categoria;
  }
   public void setValor(double valor) {
     this.valor = valor;
       
     }
     public double getValor() {
       return this.valor;
     }

     public String Salvar() {
        try {
            String dados = 
            getId() + " - "  +
            getProduto() + " -" +
            getValor() + " - " +
            getCategoria();

            FileWriter fw = new FileWriter ("Produtos.txt" , true);
            fw.write(dados + "\n");
            fw.close();
            return dados;
            

            
        } catch (Exception e) {
            return "Erro";
        }
     }

}
     
    


 

    

