
var generateParenthesis = function(n) {
    const res = [];

    function backTrack(paren, open, close){
        if(paren.length ===  2*n ){
            res.push(paren);
            return;
        }

         if (open < n) backTrack(paren + "(", open + 1, close);
        if (close < open) backTrack(paren + ")", open, close + 1);
        
    }

    backTrack("", 0, 0);
    return res;
};

console.log(generateParenthesis(3));