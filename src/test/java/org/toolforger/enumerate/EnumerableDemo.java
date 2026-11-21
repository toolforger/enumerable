package org.toolforger.enumerate;

import java.text.MessageFormat;
import java.util.Arrays;
import java.util.Iterator;

import static org.toolforger.enumerate.Enumerate.enumerate;

class EnumerableDemo {

  private static final Integer[] data = {5, 10, 23, 9098};

  @SuppressWarnings("unused")
  static void main(String[] ignored) {
    System.out.println("Using Iterable:");
    useIterable();
    System.out.println("Using Enumerate:");
    useEnumerate();
  }

  static void useIterable() {
    int index = 0;
    for (Iterator<Integer> it = Arrays.asList(data).iterator(); it.hasNext(); index++) {
      Integer value = it.next();
      System.out.println(MessageFormat.format("  {0}: {1}", index, value));
    }
  }

  private static void useEnumerate() {
    for (var e : enumerate(Arrays.asList(data))) {
      System.out.println(MessageFormat.format("  {0}: {1}", e.index(), e.value()));
    }
  }
}
