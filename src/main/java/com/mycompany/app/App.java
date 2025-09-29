package com.mycompany.app;

import org.eclipse.jdt.annotation.NonNull;

/**
 * Hello world!
 *
 */
public class App {
  private static void two(@NonNull String x) {
    System.out.println(x);
  }

  private static void one(String x) {
    two(x);
  }

  public static void main(String[] args) {
    one("Hello world!");
  }
}
