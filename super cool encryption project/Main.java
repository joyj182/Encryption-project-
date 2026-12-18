class Main {

  // functions
  //joy:
  String superHard(String text){
    String bld = "";
    String[] word = text.split(" "); 
      
      /*text.split(" ") - it breaks a string of text into individual words thats seperated by a space and places it in a array */

    for (int x = 0; x < word.length; x++){
      if(x % 2 == 0){   //odd - reversed (java starts counting at 0)
        for (int t = word[x].length() - 1; t >= 0; t--) {
            bld += word[x].charAt(t);
        }
      bld += " ";
      } 

      else{ //even - shift by 2
        for(int t =0; t<word[x].length(); t++){
          char c = (char)(word[x].charAt(t)+2);
          bld += c;
        }
      bld += " ";
      }
    }
    return bld;
  }

  String superHardDecode(String text){
    String bld = "";
    String[] word = text.split(" "); 
    for (int x = 0; x < word.length; x++){
      if(x % 2 == 0){   //odd - reversed (java starts counting at 0)
        for (int t = word[x].length() - 1; t >= 0; t--) {
            bld += word[x].charAt(t);
        }
      bld += " ";
      } 

      else{ //even - shift by 2
        for(int t =0; t<word[x].length(); t++){
          char c = (char)(word[x].charAt(t)-2);
          bld += c;
        }
      bld += " ";
      }
    }
    return bld;
  }
  
  //end

  public static void main(String[] args) {
    (new Main()).init();
  }

  void init(){
  //temperary code
    String text ="Hello, my name is joy the best"; //joy testing
    System.out.println( superHard(text) );  
    
  }
}