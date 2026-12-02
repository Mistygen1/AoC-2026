void main() throws IOException {
    BufferedReader br = new BufferedReader(new FileReader("src/input.txt"));
    String[] robot = "roygbv".split("");
    String[] order = "rvbgyo".split("");
    String[] path = br.readLine().split("");
    ArrayList<String> longerPath = new ArrayList<>();
    for(String or : order){
        for (String s : path){
            if(Objects.equals(s, or)){
                longerPath.add(s);
            }
        }
    }
    System.out.println(pathLeft(longerPath.toArray(new String[0]), robot));
}

int pathLeft(String[] path, String[] robot){
    int pivot = 0;
    int total = 0;

    for (String n : path) {
        do {
            pivot++;
            total++;
            if (pivot >= robot.length) pivot = 0;
        } while (!(Objects.equals(n, robot[pivot])));
    }
    return total;
}
