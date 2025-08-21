package PessoaApp.utils;

import PessoaApp.dto.inputs.PessoaInputDTO;

import java.util.ArrayList;

public class NormalizeUtils {

    private NormalizeUtils() {}

    public static void normalizePessoa(PessoaInputDTO dto) {
        if (dto == null) return;

        // Normaliza campos simples
        dto.setName(normalizeName(dto.getName()));

        // Normaliza lista de endereços
        if (dto.getEnderecos() == null) dto.setEnderecos(new ArrayList<>());

        dto.setEnderecos(dto.getEnderecos().stream()
                .peek(e -> e.setRua(normalizeName(e.getRua())))
                .peek(e -> e.setCidade(normalizeName(e.getCidade())))
                .peek(e -> e.setCep(normalizeCep(e.getCep())))
                .toList()
        );
    }

    public static String normalizeName(String name) {
        if (name == null) return null;
        return StringUtils.toTitleCase(name.trim().replaceAll("\\s+", " "));
    }

    public static String normalizeEmail(String email) {
        if (email == null) return null;
        return email.trim().toLowerCase();
    }

    public static String normalizeCep(String cep) {
        if (cep == null) return null;
        return cep.replaceAll("[^0-9]", "");
    }

    public static String normalizePhone(String phone) {
        if (phone == null) return null;
        return phone.replaceAll("\\D", ""); // remove tudo que não é número
    }
}
