package Application;

public class Atendimento {
    private Animal animal;
    private Veterinario veterinario;
    private String data;
    private String sintomas;
    private String diagnostico;

    public Atendimento(Animal animal, Veterinario veterinario, String data, String sintomas, String diagnostico) {
        this.animal = animal;
        this.veterinario = veterinario;
        this.data = data;
        this.sintomas = sintomas;
        this.diagnostico = diagnostico;
    }

    public void mostrarResumo() {
    	System.out.println("---------------------------------------------------");
        System.out.println("=== Resumo do Atendimento ===");
        animal.exibirInformacoes();
        veterinario.exibirInformacoes();
        System.out.println("Data: " + data);
        System.out.println("Sintomas: " + sintomas);
        System.out.println("Diagnóstico: " + diagnostico);
    }
}

