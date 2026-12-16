package es.ies.lazaro;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;


public class ProcesadorCalidadAire {
  private static final String RED = "[31;1m";
  private static final String GREEN = "[32;1m";
  private static final String BLUE = "[34;1m";
  private static final String YELLOW = "[33;1m";
  private static final String PURPLE = "[35;1m";

  private final static Path ORIGEN = Path.of("lecturas.txt");
  private final static Path DESTINO = Path.of("centro_superan.txt");
  private final static Path INCIDENCIAS = Path.of("incidencias");
  private final static Path BINARIO = Path.of("historico_centro.dat");

  public static void main(String[] args) {
    if (!Files.exists(ORIGEN) || !Files.isReadable(ORIGEN)) {
      error("No se puede leer o no existe " + ORIGEN.toAbsolutePath());
      try {
        boolean exists = Files.deleteIfExists(INCIDENCIAS);
        if (exists)
          error("Se ha borrado la carpeta incidencias anterior");
        Files.createDirectory(INCIDENCIAS);
        System.out.println(GREEN + "Se ha creado la carpeta " + INCIDENCIAS.toString());
      } catch (IOException e) {
        error("No se puede crear la carpeta " + INCIDENCIAS.toAbsolutePath() + ": " + e.getMessage());
      }
      System.exit(0);
    }

    procesar(ORIGEN, DESTINO);
    writeBinario(DESTINO, BINARIO);
    readBinario(BINARIO);
  }

  private static void procesar(Path origen, Path destino) {
    try (BufferedReader br = new BufferedReader(new FileReader(origen.toFile(), StandardCharsets.UTF_8));
        BufferedWriter bw = new BufferedWriter(new FileWriter(destino.toFile(), StandardCharsets.UTF_8))) {
      String line;
      int discard = 0;
      double nivel;
      int hora;

      while ((line = br.readLine()) != null) {
        String[] fields = line.split(";");

        if (fields.length != 5) {
          discard++;
          continue;
        }

        if (!fields[1].equalsIgnoreCase("centro")) {
          continue;
        }

        try {
          nivel = Double.parseDouble(fields[3]);
        } catch (NumberFormatException e) {
          discard++;
          continue;
        }

        if (nivel <= 40) {
          continue;
        }

        try {
          hora = Integer.parseInt(fields[2]);
        } catch (NumberFormatException e) {
          discard++;
          continue;
        }

        if (hora < 0 || hora > 23) {
          discard++;
          continue;
        }

        if (!fields[4].equals("true") && !fields[4].equals("false")) {
          discard++;
          continue;
        }

        bw.write(fields[0] + ";" + fields[1] + ";" + fields[2] + ";" + fields[3] + ";" + fields[4]);
        bw.newLine();
      }

      error("Se han descartado " + discard + " líneas");
    } catch (IOException e) {
      error("Error de E/S: " + e.getMessage());
    } catch (Exception e) {
      error("Error general: " + e.getMessage());
    }
  }

  private static void writeBinario(Path origen, Path destino) {
    try (BufferedReader br = new BufferedReader(new FileReader(origen.toFile(), StandardCharsets.UTF_8));
        DataOutputStream dos = new DataOutputStream(new FileOutputStream(destino.toFile()))) {
      String line;
      double nivel;
      int hora;

      while ((line = br.readLine()) != null) {
        String[] fields = line.split(";");

        try {
          nivel = Double.parseDouble(fields[3]);
        } catch (NumberFormatException e) {
          continue;
        }

        try {
          hora = Integer.parseInt(fields[2]);
        } catch (NumberFormatException e) {
          continue;
        }

        boolean alerta = Boolean.parseBoolean(fields[4]);

        dos.writeInt(hora);
        dos.writeDouble(nivel);
        dos.writeBoolean(alerta);
      }
    } catch (IOException e) {
      error("Error de E/S: " + e.getMessage());
    } catch (Exception e) {
      error("Error general: " + e.getMessage());
    }
  }

  private static void readBinario(Path origen) {
    double total = 0;
    int registros = 0;
    int alertasActivas = 0;
    try (DataInputStream dis = new DataInputStream(new FileInputStream(origen.toFile()))) {
      while (true) {
        int hora = dis.readInt();
        if (String.valueOf(hora) != null) {
          registros++;
        }
        double nivel = dis.readDouble();
        total += nivel;
        boolean alerta = dis.readBoolean();
        if (alerta)
          alertasActivas++;
      }

    } catch (EOFException e) {
      System.out.println(BLUE + "Registros totales: " + registros);
      System.out.printf(Locale.ROOT, "%sMedia de dióxido de nitrógeno: %.2f%n", PURPLE, (total / registros));
      System.out.println(YELLOW + "Alertas activas: " + alertasActivas);
    } catch (IOException e) {
      error("Error de E/S: " + e.getMessage());
    } catch (Exception e) {
      error("Error general: " + e.getMessage());
    }
  }

  private static void error(String msg) {
    System.out.println(RED + msg);
  }

}