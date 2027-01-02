class Solution {
    fun secondHighest(s: String): Int {
        var max = -1
        var secondMax = -1

        for(char in s){
            if(char.isDigit()){
                var digit=char.digitToInt()

                if(digit > max){
                    secondMax=max
                    max=digit
                }
                else if(digit <max && digit >secondMax){
                    secondMax=digit
                }
            }
        }
        return secondMax
    }
}