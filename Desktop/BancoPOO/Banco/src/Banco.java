public class Banco {
    private String nombreBanco;
    private String nombreUsuario;
    private int pin;

    public Banco(String nombreBanco, String nombreUsuario, int pin) {
        this.nombreBanco = nombreBanco;
        this.nombreUsuario = nombreUsuario;
        this.pin = pin;
    }

    public String getNombreBanco() {
        return nombreBanco;
    }

    public void setNombreBanco(String nombreBanco) {
        this.nombreBanco = nombreBanco;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public int getPin() {
        return pin;
    }

    public void setPin(int pin) {
        this.pin = pin;
    }
}



