public class Obj {
    private String url;
    private String titulo;

    public Obj() {
    }

    public Obj(String titulo, String url) {
        this.titulo = titulo;
        this.url = url;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void mostrar() {
        System.out.println("Titulo: " + titulo);
        System.out.println("URL: " + url);
        System.out.println("---------------------");
    }
    
}
