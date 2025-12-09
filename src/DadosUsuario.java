import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
public class DadosUsuario {
    private static final String ARQUIVO = "usuario.txt";
    //LISTA DE USUARIOS SALVOS
    public static ArrayList<String[]> usuarios = new ArrayList<>();
    //salvar usuarios sem apagar os outros
    public static void salvarUsuario(String login, String senha) {
        try (FileWriter fw = new FileWriter(ARQUIVO, true)) {
            fw.write(login + ";" + senha + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    //carregar todas as contas do arquivo
    public static void carregarUsuarios() {
        usuarios.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(ARQUIVO))) {
            String linha;
            while ((linha = br.readLine()) != null) {
            String[] partes = linha.split(";");
            if (partes.length == 2) {
                usuarios.add(partes);
            }
                
            }
        } catch (IOException e) {
            
        }
    }
    //VALIDAR LOGIN PRA QUALQUER CONTA SALVA
    public static boolean validarLogin(String login, String senha) {
        for (String[] user : usuarios) {
            if (user[0].equals(login) && user[1].equals(senha)) {
                return true;
                
            }
        }
        return false;
    }
    public static boolean usuarioExiste(String login) {
        for (String[] user : usuarios) {
        if (user[0].equals(login)) {
            return true;
            
    }
    }
        return false;
    }
    public static void resetarSenha(String login, String novaSenha) {
        carregarUsuarios();
        ArrayList<String[]> novaLista = new ArrayList<>();

    for (String[] user : usuarios) {
        if (user[0].equals(login)) {
            novaLista.add(new String[]{login, novaSenha});
        } else {
            novaLista.add(user);
        }
    }
    
    usuarios = novaLista;
    
    try (FileWriter fw = new FileWriter(ARQUIVO)) {
        for (String[] u : usuarios) {
            fw.write(u[0] + ";" + u[1] + "\n");
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
}

    

    
    
    
    public static String loginCadastrado = null;
    public static String senhaCadastrada = null;
}



