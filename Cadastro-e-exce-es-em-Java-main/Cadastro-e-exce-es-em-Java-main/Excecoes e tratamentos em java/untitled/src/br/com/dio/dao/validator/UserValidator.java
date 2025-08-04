package br.com.dio.dao.validator;

import br.com.dio.dao.expection.ValidatorExpection;
import model.UserModel;

public class UserValidator {

    private UserValidator() {

    }

    public static void verifyModel(final UserModel model) throws ValidatorExpection {
        if (StringIsBlank(model.getName()))
            throw new ValidatorExpection("Informe um nome válido");
        if (model.getName().length() <= 1)
            throw new ValidatorExpection("O nome deve ter mais de um caracter");
        if (StringIsBlank(model.getEmail()))
            throw new ValidatorExpection("Informe um email válido");
        if ((!model.getEmail().contains("@")) || (!model.getEmail().contains(".")))
            throw new ValidatorExpection("Informe um email válido");
    }

    private static boolean StringIsBlank(final String value){
        return value == null || value.isBlank();
    }
}
