import org.example.API;
import org.example.Pokemon;

import static java.lang.IO.println;

void main(){
    API api = new API();

    try{
        println(api.getPokemonByName("charizard"));

    } catch (Exception e){
        System.err.println(e.getMessage());             //err lo scrive in rosso
    }



}