package br.com.alunoonline.api.domain.professor;

public record DadosDetalhamentoProfessor(Long id, String nome, String email, String cpf) {

    public DadosDetalhamentoProfessor(Professor professor) {
        this(professor.getId(), professor.getNome(), professor.getEmail(),professor.getCpf());
    }
}