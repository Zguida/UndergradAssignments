import java.util.ArrayList;

class arrayCombinations{
    public static ArrayList<ArrayList<Character>> recurseCombinations(ArrayList<Character> array){
        ArrayList<ArrayList<Character>> withoutFirst= new ArrayList<>();
        ArrayList<ArrayList<Character>> withFirst = new ArrayList<>();

        if (array.isEmpty()){
            ArrayList<ArrayList<Character>> finalCase = new ArrayList<>();
            finalCase.add(new ArrayList<>());
            return finalCase;
        }

        ArrayList<Character> holderArray = array;
        char first = holderArray.get(0);
        ArrayList<Character> rest = new ArrayList<>(holderArray);
        rest.removeFirst();
        withoutFirst.addAll(recurseCombinations(rest)); 

        for (ArrayList<Character> missingFirst : withoutFirst){
            ArrayList<Character> missingFirstDup = new ArrayList<>(missingFirst);
            missingFirstDup.add(first);
            withFirst.add(missingFirstDup);
        }

        withoutFirst.addAll(withFirst);
        return withoutFirst;

    }

    public static void main(String[] args){
        ArrayList<Character> testArray = new ArrayList<>();
        testArray.add('a');
        testArray.add('b');
        testArray.add('c');
        System.out.println(recurseCombinations(testArray));
    }
}