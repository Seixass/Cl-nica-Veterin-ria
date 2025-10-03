package Application;

public class Main {
    public static void main(String[] args) {
        // Criando objetos
        Dono dono1 = new Dono("Carlos Silva", "123.456.789-00", "(82) 99999-0000");
        Animal animal1 = new Animal("Rex", "Cachorro", "Labrador", 5, 30.5);
        Veterinario vet1 = new Veterinario("Dra. Ana Souza", "CRMV-12345", "Clínica Geral");

        // Exibir informações
        dono1.mostrarDados();
        animal1.exibirInformacoes();
        vet1.exibirInformacoes();

        // Criando atendimento
        Atendimento atendimento1 = new Atendimento(
            animal1,
            vet1,
            "26/09/2025",
            "Febre e falta de apetite",
            "Infecção leve. Prescrito antibiótico."
        );

        atendimento1.mostrarResumo();
    }
}
