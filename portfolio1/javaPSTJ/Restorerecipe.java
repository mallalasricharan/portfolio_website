package javaPSTJ;
import java.util.*;
public class Restorerecipe{
      public static void main(String[] args) {
          try (Scanner sc = new Scanner(System.in)) {
              if (!sc.hasNextInt()) {
                  System.err.println("Error: Expected an integer for N");
                  return;
              }

              int N = sc.nextInt();
              sc.nextLine(); 
              String line = "";
              while (sc.hasNextLine()) {
                  line = sc.nextLine().trim();
                  if (!line.isEmpty()) break;
              }

              List<String> shuffled = new ArrayList<>();
              if (line.equalsIgnoreCase("shuffled")) {
                  for (int i = 0; i < N; i++) {
                      if (sc.hasNextLine()) shuffled.add(sc.nextLine());
                      else shuffled.add("");
                  }
              } else {
                  System.err.println("Error: Expected 'shuffled' but got '" + line + "'");
                  return;
              }
              String next = "";
              while (sc.hasNextLine()) {
                  next = sc.nextLine().trim();
                  if (!next.isEmpty()) break;
              }

              List<String> original = new ArrayList<>();
              if (next.equalsIgnoreCase("original")) {
                  for (int i = 0; i < N; i++) {
                      if (sc.hasNextLine()) original.add(sc.nextLine());
                      else original.add("");
                  }
              } else {
                  System.err.println("Error: Expected 'original' but got '" + next + "'");
                  return;
              }
              Map<String, Integer> pos = new HashMap<>();
              for (int i = 0; i < N; i++) pos.put(original.get(i), i);

              int[] start = new int[N];
              for (int i = 0; i < N; i++) {
                  String s = shuffled.get(i);
                  if (!pos.containsKey(s)) {
                      System.err.println("Error: Shuffled item not found in original -> " + s);
                      return;
                  }
                  start[i] = pos.get(s);
              }

              int[] target = new int[N];
              for (int i = 0; i < N; i++) target[i] = i;
              if (Arrays.equals(start, target)) {
                  System.out.println(0);
                  return;
              }
              String startKey = keyOf(start);
              Queue<int[]> q = new ArrayDeque<>();
              Queue<Integer> distQ = new ArrayDeque<>();
              Set<String> seen = new HashSet<>();

              q.add(start);
              distQ.add(0);
              seen.add(startKey);
              while (!q.isEmpty()) {
                  int[] cur = q.poll();
                  int d = distQ.poll();
                  for (int i = 0; i < N; i++) {
                      for (int j = i; j < N; j++) {
                          List<Integer> list = new ArrayList<>();
                          for (int x = 0; x < N; x++) list.add(cur[x]);
                          List<Integer> seg = new ArrayList<>();
                          for (int x = i; x <= j; x++) seg.add(list.get(x));
                          for (int x = 0; x <= (j - i); x++) list.remove(i);
                          for (int posIns = 0; posIns <= list.size(); posIns++) {
                              if (posIns == i) continue;
                              List<Integer> nextList = new ArrayList<>(list);
                              nextList.addAll(posIns, seg);
                              int[] arr = new int[N];
                              for (int k = 0; k < N; k++) arr[k] = nextList.get(k);
                              String kstr = keyOf(arr);
                              if (seen.contains(kstr)) continue;
                              if (Arrays.equals(arr, target)) {
                                  System.out.println(d + 1);
                                  return;
                              }
                              seen.add(kstr);
                              q.add(arr);
                              distQ.add(d + 1);
                          }
                      }
                  }
              }

              System.out.println(N);
          }
      }

      private static String keyOf(int[] arr) {
          StringBuilder sb = new StringBuilder();
          for (int i = 0; i < arr.length; i++) {
              if (i > 0) sb.append(',');
              sb.append(arr[i]);
          }
          return sb.toString();
      }
  }