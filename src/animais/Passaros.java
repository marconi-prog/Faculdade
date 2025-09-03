package animais;

public class Passaros {
    //atributos e caracteristicas dos passaros
    //sempre coloca o seu tipo de dado como private para proteger seus dados
    private String bico;
    private String pe;
    private boolean imitarsons;
    private String cores;

    //construtor e metodos especiais para criar novos objetos
    public Passaros(String bico, String pe, boolean imitarsons, String cores){
        this.bico = bico;
        this.pe = pe;
        this.imitarsons = imitarsons;
        this.cores = cores;

    }
    //metodo de acesso get e set
    public String getBico(){
        return bico;
    }
    //sempre colocar o tipo de dado no set "ex como no bico esta como String devemos colocar (String bico)"
    public void setBico(String bico){
        this.bico = bico;
    }
    public String getPe(){
        return pe;
    }
    public void setPe(String pe){
        this.pe = pe;
    }

    public boolean isImitarsons() {
        return imitarsons;
    }

    public void setImitarsons(boolean imitarsons) {
        this.imitarsons = imitarsons;
    }
    public String getCores(){
        return cores;
    }
    public void setCores(String cores){
        this.cores = cores;
    }
    //aqui criamos acoes para os passaros
    public void emitirsom(){
        if(imitarsons){
            System.out.println("ola");
        } else {
            System.out.println("caw caw");
        }
    }
    public void voar(){
        System.out.println("o passaro esta voando");
    }
    public void comer(){
        System.out.println("o passaro esta comendo");
    }
    //fazemos agora o toString para exibir os dados dos passaros no main
    public String toString() {
        return "%n Ficha do passaro" +
                "%n bico" + bico +
                "%n pe" + pe +
                "%ncores" + cores +
                "%n imitarsons" + imitarsons;
    }
}
