
package Logica;

public class Datos implements DatosInterface {

    protected String nombre;
    protected String edad;
    protected String peso;
    protected String altura;
    protected String musculo;
    protected Double calcularIMC;

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String getEdad() {
        return edad;
    }

    @Override
    public void setEdad(String edad) {
        this.edad = edad;
    }

    @Override
    public String getPeso() {
        return peso;
    }

    @Override
    public void setPeso(String peso) {
        this.peso = peso;
    }

    @Override
    public String getAltura() {
        return altura;
    }

    @Override
    public void setAltura(String altura) {
        this.altura = altura;
    }

    @Override
    public String getMusculo() {
        return musculo;
    }

    @Override
    public void setMusculo(String musculo) {
        this.musculo = musculo;
    }

    @Override
    public String calcularIMC() {

        double peso2 = Double.parseDouble(this.peso);
        double altura2 = Double.parseDouble(this.altura) / 100; // Convertir de cm a m
        double imc = peso2 / Math.pow(altura2, 2);

        // Formatear el valor de IMC para tener un máximo de un decimal
        String imcFormateado = String.format("%.1f", imc);

        if (imc < 18.5) {
            return "Tu IMC es: " + imcFormateado + ", lo cual es considerado bajo.";
        } else if (imc >= 18.5 && imc <= 24.9) {
            return "Tu IMC es: " + imcFormateado + ", lo cual es considerado normal.";
        } else {
            return "Tu IMC es: " + imcFormateado + ", lo cual es considerado alto.";
        }
    }

    @Override
    public String generarRecomendaciones() {
        String imc = calcularIMC();
        String recomendaciones = ""; // Aquí se almacenarán las recomendaciones de alimentación

        if (imc.contains("bajo")) {
            recomendaciones = "Es importante que incluyas una mayor cantidad de proteínas y carbohidratos en tu dieta. También, trata de hacer comidas más frecuentes con porciones más pequeñas.";
        } else if (imc.contains("normal")) {
            recomendaciones = "¡Buen trabajo! Continúa con una dieta equilibrada rica en frutas, verduras, proteínas magras y granos integrales.";
        } else {
            recomendaciones = "Es recomendable que sigas una dieta baja en grasas saturadas y azúcares. Asegúrate de incluir muchas frutas, verduras y granos integrales en tu dieta.";
        }

        return recomendaciones;
    }
}
