// DANIEL PEREIRA DA COSTA - RA: 1013783
package controller;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Scanner;

public class CtrlPrograma {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        System.out.println("Entre com o nome da classe (com pacote, ex: model.Turma): ");
        String nomeDaClasse = teclado.nextLine();

        try {
            Class<?> umaClasse = Class.forName(nomeDaClasse);
            System.out.println("Instanciando um objeto da " + umaClasse.getName());

            // Construtor padrão
            Constructor<?> construtor = umaClasse.getConstructor();
            Object novoObjeto = construtor.newInstance();
            System.out.println(novoObjeto);
            System.out.println();

            // Processar cada atributo
            for (Field atributo : umaClasse.getDeclaredFields()) {
                String nomeAtributo = atributo.getName();
                String nomeMetodoSet = "set" + Character.toUpperCase(nomeAtributo.charAt(0))
                        + nomeAtributo.substring(1);

                Class<?> tipoAtributo = atributo.getType();
                Method metodoSet = null;

                try {
                    if (tipoAtributo.equals(String.class)) {
                        metodoSet = umaClasse.getMethod(nomeMetodoSet, String.class);
                        System.out.println("Entre com o valor para " + nomeAtributo + " (String):");
                        String valor = teclado.nextLine();
                        metodoSet.invoke(novoObjeto, valor);

                    } else if (tipoAtributo.equals(int.class) || tipoAtributo.equals(Integer.class)) {
                        metodoSet = umaClasse.getMethod(nomeMetodoSet, int.class);
                        System.out.println("Entre com o valor para " + nomeAtributo + " (int):");
                        int valor = lerInteiro(teclado);
                        metodoSet.invoke(novoObjeto, valor);

                    } else if (tipoAtributo.equals(double.class) || tipoAtributo.equals(Double.class)) {
                        metodoSet = umaClasse.getMethod(nomeMetodoSet, double.class);
                        System.out.println("Entre com o valor para " + nomeAtributo + " (double):");
                        double valor = lerDouble(teclado);
                        metodoSet.invoke(novoObjeto, valor);

                    } else {
                        System.out.println("Tipo não suportado para o atributo: " + tipoAtributo);
                        continue;
                    }

                    System.out.println("Estado do Objeto: " + novoObjeto);
                    System.out.println();

                } catch (NoSuchMethodException e) {
                    System.out.println("Método " + nomeMetodoSet + " não encontrado para " + tipoAtributo);
                } catch (IllegalArgumentException e) {
                    System.out.println("Erro ao passar argumento para " + nomeMetodoSet + ": " + e.getMessage());
                } catch (InvocationTargetException e) {
                    System.out.println("Erro ao invocar método: " + e.getCause());
                }
            }

            System.out.println("Objeto final: " + novoObjeto);

        } catch (ClassNotFoundException e) {
            System.out.println("Classe " + nomeDaClasse + " não encontrada");
        } catch (NoSuchMethodException | SecurityException | InstantiationException |
                 IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            System.out.println("Erro: " + e.getMessage());
            e.printStackTrace();
        } finally {
            teclado.close();
        }
    }

    // Métodos auxiliares para entrada robusta
    private static int lerInteiro(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.println("Erro: digite um número inteiro!");
            scanner.next(); // descarta entrada inválida
        }
        int valor = scanner.nextInt();
        scanner.nextLine(); // limpa buffer
        return valor;
    }

    private static double lerDouble(Scanner scanner) {
        while (!scanner.hasNextDouble()) {
            System.out.println("Erro: digite um número decimal!");
            scanner.next(); // descarta entrada inválida
        }
        double valor = scanner.nextDouble();
        scanner.nextLine(); // limpa buffer
        return valor;
    }
}