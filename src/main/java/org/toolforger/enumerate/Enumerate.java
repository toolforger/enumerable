package org.toolforger.enumerate;

import java.util.Iterator;

public class Enumerate {

  public static <T> Iterable<IndexedValue<T>> enumerate(Iterable<T> base) {
    return () ->

      new Iterator<>() {

        private final Iterator<T> baseIterator = base.iterator();
        private int index = 0;

        @Override
        public boolean hasNext() {
          return baseIterator.hasNext();
        }

        @Override
        public IndexedValue<T> next() {
          return new IndexedValue<>(index++, baseIterator.next());
        }
      };
  }
}
