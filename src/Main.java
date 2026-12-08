//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    //Listas criada por IA.
    List<Funcionario> funcionarios = Arrays.asList(
            new Funcionario(1975, 2500.00, "CLT", "Carlos", 51),
            new Funcionario(1978, 3500.00, "PJ", "Ana", 48),
            new Funcionario(1980, 1800.00, "Temporário", "João", 46),
            new Funcionario(1985, 5000.00, "CLT", "Maria", 41),
            new Funcionario(1982, 2800.00, "PJ", "Pedro", 44),
            new Funcionario(1979, 4200.00, "CLT", "Juliana", 47),
            new Funcionario(1983, 1600.00, "Estágio", "Lucas", 43),
            new Funcionario(1976, 6000.00, "CLT", "Fernanda", 50),
            new Funcionario(1981, 3200.00, "PJ", "Rafael", 45),
            new Funcionario(1977, 2000.00, "Temporário", "Camila", 49),
            new Funcionario(1975, 4500.00, "CLT", "Marcos", 51),
            new Funcionario(1984, 3800.00, "PJ", "Patrícia", 42),
            new Funcionario(1978, 2900.00, "Temporário", "Bruno", 48),
            new Funcionario(1982, 5200.00, "CLT", "Amanda", 44),
            new Funcionario(1980, 3100.00, "PJ", "Gabriel", 46),
            new Funcionario(2002, 1500.00, "Jovem Aprendiz", "Lucas Junior", 24),
            new Funcionario(2003, 1800.00, "Estágio", "Beatriz", 23),
            new Funcionario(2004, 2000.00, "CLT", "Matheus", 22),
            new Funcionario(2005, 1400.00, "Temporário", "Isabela", 21),
            new Funcionario(2006, 1600.00, "Estágio", "Thiago", 20),
            new Funcionario(2007, 1300.00, "Jovem Aprendiz", "Larissa", 19),
            new Funcionario(2008, 1200.00, "PJ", "Enzo", 18),
            new Funcionario(2001, 2200.00, "CLT", "Mariana", 25),
            new Funcionario(2003, 1900.00, "Temporário", "Felipe", 23),
            new Funcionario(2005, 1700.00, "Estágio", "Gabriela", 21)
    );

    List<Integer> numeros = Arrays.asList(51, 48, 46, 41, 44, 47, 43, 50, 45, 49, 51, 42, 48, 44, 46);

    //Metodo 1.
    List<Funcionario> funcionarios1 = funcionarios.stream().filter(f -> f.getDataDeNascimento() > 1975 && f.getDataDeNascimento() < 1985 && f.getSalario() <= 3000 )
            .collect(Collectors.toUnmodifiableList());

    for (Funcionario funcionario : funcionarios1)
        System.out.println(funcionario);

    //Metodo 2.
    int resultado = numeros.stream().filter(n -> n % 2 == 0).mapToInt(Integer::intValue).sum();

    System.out.println(resultado);
    System.out.println();

    //Metodo 3.
    List<Funcionario> funcionarios2 = funcionarios.stream().filter(f -> f.getTipoDeContrato().equals("CLT") && f.getIdade() < 25)
            .sorted(Comparator.comparing(Funcionario::getSalario).reversed()).limit(30).toList();

    for (Funcionario funcionario : funcionarios2)
        System.out.println(funcionario);
}