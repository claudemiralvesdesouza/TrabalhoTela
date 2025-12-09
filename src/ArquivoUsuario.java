
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
class ArquivoUsuario {

    private static final String CAMINHO = "usuario.txt";

    // salvar login e senha
    public static void salvar(String login, String senha) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(CAMINHO))) {
            bw.write(login);
            bw.newLine();
            bw.write(senha);
        } catch (Exception e) {
        }
    }

    // carregar login e senha
    public static void carregar() {
        try (BufferedReader br = new BufferedReader(new FileReader(CAMINHO))) {
            
            String login = br.readLine();
            String senha = br.readLine();

            if(login != null && senha != null) {
                DadosUsuario.loginCadastrado = login;
                DadosUsuario.senhaCadastrada = senha;
            }

        } catch (Exception e) {
 
        }
    }
}
