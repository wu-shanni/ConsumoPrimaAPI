import org.example.API;

import static java.lang.IO.println;
import static java.lang.IO.readln;

void main(){
    API api = new API();

    try{
        println(api.getPokemonByName(readln("\nInserisci il nome del pokemon:  ")));

    } catch (Exception e){
        System.err.println(e.getMessage());             //err lo scrive in rosso
    }

}