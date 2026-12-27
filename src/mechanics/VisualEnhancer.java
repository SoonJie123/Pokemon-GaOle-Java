package mechanics;

import core.Pokemon;
import core.PokeBall;

public class VisualEnhancer {

    public void displayPokemonArt(Pokemon pokemon) {
        System.out.println("\n=== Pokémon Art ===");
        System.out.print("[" + pokemon.getDiskNumber() + "] ");
        System.out.print(pokemon.getName());
        System.out.print(" | Type: " + pokemon.getType().getTypeName());
        System.out.print(" | Grade: " + pokemon.getGradeStar());
        System.out.println(" | HP: " + pokemon.getHp());
        		
        if (pokemon.getHp() <= 0) {
        	System.out.print(getFaintedPokemonArt(pokemon.getName().toLowerCase()));
        }else {
        	System.out.print(getPokemonArt(pokemon.getName().toLowerCase()));
        }
    }

    public String getPokemonArt(String pokemonName) {
    	pokemonName = pokemonName.toLowerCase();
        switch (pokemonName) {
            case "mewtwo":
                return """
                       ~~~~~~
                     (  O O  )
                     (   >    ) ~ Mewtwo ~
                       ~~~~~~
                """;
            case "rayquaza":
                return """
                       .--.
                     / _.-'
                 .-'--' ~ Rayquaza ~
                """;
            case "greninja":
                return """
                      __/\\__
                     ( O _ O ) ~ Greninja ~
                      \\____/
                """;
            case "charmander":
                return """
                      ~~~
                     ( ^_^ ) ~ Charmander ~
                     /     \\
                    ~~~  ~~~
                """;
            case "charizard":
                return """
                       /\\_/\\
                      (🔥_🔥) ~ Charizard ~
                      <   >
                      (   )
                     /     \\
                """;
            case "bulbasaur":
                return """
                     ~~~~~
                    ( 🌱_🌱 ) ~ Bulbasaur ~
                    {     }
                     ~~~~~
                """;
            case "squirtle":
                return """
                     ~~~~~
                    ( ^_O ) ~ Squirtle ~
                     \\___/
                      /|\\
                """;
            case "golem":
                return """
                      ______
                     [  -  ] ~ Golem ~
                     [______]
                """;
            case "volcanion":
                return """
                      ~~~~
                     {🔥🔥} Volcanion
                     {🔥🔥}
                """;
            case "latios":
                return """
                       ~~~~
                     <° °> Latios
                     {~~~}
                """;
            case "moltres":
                return """
                       /\\_/\\
                      {🔥 🔥} ~ Moltres ~
                       ----
                """;
            case "pikachu":
                return """
                       ∩  ∩ 
                     (●´⩊`●)  _⫽  pika~
                     ʕ      ʔ⫻
                     ◝⋃   ⋃◜ 
                """; 
            case "lucario":
                return """
                      /\\_/\\
                     ( °_° ) ~ Lucario ~
                      \\___/
                """;
            case "tyranitar":
                return """
                     ^^^^^^^
                     [ O_O ] Tyranitar
                     {____}
                """;
            case "blaziken":
                return """
                     |\\|//
                    ( ° -°)
                     \\_T_/   ~Blaziken~
                """;
            case "garchomp":
                return """
                     ^^^^^^
                    /Garchomp\\
                   <~~~~~~~~~~>
                """;
            case "lapras":
                return """
                       ~~~~
                      |\\_/|  ~ Lapras ~
                     ( ° _ °)
                     ~~~
                """;
            case "jolteon":
                return """
                      /\\_/\\
                     ( ⚡_⚡ ) Jolteon strikes!
                     ~~~
                """;
            case "snorlax":
                return """
                      _______
                     |  . .  |
                     |   >   |  ~Snorlax~
                     |_______|
                """;
            case "popplio":
            	return """
                        ⁔
                     o< ^ ৲   ~Popplio~
                       ***◟
                       ⩗ ∪ ∟    
                  """;
            case "litten":
            	return """
                     ▲ ▲  
                  = ⩌⨪⩌ =     ⨜   litten.
                     |-------|∬
                    ⩗ ⩗     7
                  """;
            case "rowlet":
            	return """
                      ◜ʘ ∇ʘ◝
                      u ⋳⋈⋻ u   rowlet ~
                      ◟____◞
                       m   m
                  """;
            case "gyarados":
            	return """
                      ↖↖   ↖
                      ◜  ↖  \\
                     ʃ →→◄ ⊾ T⊿>   gyarados -
                    ſ--→◜◅ ← ▱▻
                   ʃ----ſ    ||
                  """;
            case "blastoise":
            	return """
                          Π
                      ⁔ſ `⩊´ ɿ⁔
                      °)      (°   blastoise
                      ɷ◟_____ ɷ
                       ⩄     ◜⩄
                      
                  """;
            case "incineroar":
            	return """
                       ▲  ▲
                     ⪑ `◡´ ⪒      Incineroar
                     ἵ_[⊤  ]_Υ
                        |T|
                       ſ   ↘
                  """;
            default: 
                return """
                      ~~~ Unknown Pokémon ~~~
                """;
        }
    }
    
    public String getFaintedPokemonArt(String pokemonName) {
    	pokemonName = pokemonName.toLowerCase();
        switch (pokemonName) {
            case "mewtwo":
                return """
                       ~~~~~~
                     (  x x  )
                     (   q    ) ..Mewtwo
                       ~~~~~~
                """;
            case "rayquaza":
                return """
                       .--.
                     / _.-'
                 .-'--'   ..Rayquaza
                """;
            case "greninja":
                return """
                      __/\\__
                     ( x _ x ) ..Greninja
                      \\____/
                """;
            case "charmander":
                return """
                      ~~~
                     ( x_x ) ..Charmander
                     /     \\
                    ~~~  ~~~
                """;
            case "charizard":
                return """
                      /\\_/\\
                      (x_x) ..Charizard
                      <   >
                      (   )
                     /     \\
                """;
            case "bulbasaur":
                return """
                     ~~~~~
                    ( x_x ) ..Bulbasaur  
                    {     }
                     ~~~~~
                """;
            case "squirtle":
                return """
                     ~~~~~
                    ( x_x ) ..Squirtle 
                     \\___/
                      /|\\
                """;
            case "golem":
                return """
                      ______
                     [  x  ] ..Golem 
                     [______]
                """;
            case "volcanion":
                return """
                      ~~~~
                     {xx} ..Volcanion
                     {🔥🔥}
                """;
            case "latios":
                return """
                       ~~~~
                     <x x> ..Latios
                     {~~~}
                """;
            case "moltres":
                return """
                      /\\_/\\
                      {x x}   ..Moltres
                       ----
                """;
            case "pikachu":
                return """
                       ∩  ∩ 
                     (●x_x●)  _⫽  ..pika
                     ʕ      ʔ⫻
                     ◝⋃   ⋃◜ 
                """; 
            case "lucario":
                return """
                      /\\_/\\
                     ( x_x )  ..Lucario
                      \\___/
                """;
            case "tyranitar":
                return """
                     ^^^^^^^
                     [ x_x ] ..Tyranitar
                     {____}
                """;
            case "blaziken":
                return """
                     |\\|//
                    ( x _x)
                     \\_T_/   ..Blaziken
                """;
            case "garchomp":
                return """
                       ^^^^^^
                    /..Gxrchomp\\
                    <~~~~~~~~~~>
                """;
            case "lapras":
                return """
                       ~~~~
                      |\\_/|  ..Lapras 
                     ( x _ x)
                     ~~~
                """;
            case "jolteon":
                return """
                      /\\_/\\
                     ( x_x  ) Jolteon...
                     ~~~
                """;
            case "snorlax":
                return """
                      _______
                     |  x x  |
                     |   >   |  ..Snorlax
                     |_______|
                """;
            case "popplio":
            	return """
                        ⁔
                     o< x ৲   ..Popplio
                       ***◟
                       ⩗ ∪ ∟    
                  """;
            case "litten":
            	return """
                     ▲ ▲  
                  = x⨪x =     ⨜   ..litten
                     |-------|∬
                    ⩗ ⩗     7
                  """;
            case "rowlet":
            	return """
                      ◜x ∇x◝
                      u ⋳⋈⋻ u   ..rowlet
                      ◟____◞
                       m   m
                  """;
            case "gyarados":
            	return """
                      ↖↖   ↖
                      ◜  ↖  \\
                     ʃ →→◄ x Tx>   ..gyarados
                    ſ--→◜◅ ← q▻
                   ʃ----ſ    ||
                  """;
            case "blastoise":
            	return """
                          Π
                      ⁔ſ x.x ɿ⁔
                      °)      (°   ..blastoise
                      ɷ◟_____ ɷ
                       ⩄     ◜⩄
                      
                  """;
            case "incineroar":
            	return """
                       ▲  ▲
                     ⪑ x_x ⪒      ..Incineroar
                      /[⊤  ]∖
                        |T|
                       ſ   ↘
                  """;
            default: 
                return """
                      ~~~ ..Unknown Pxkémxn ~~~
                """;
        }
    }

    public void displayBattleAnimationStart(Pokemon attacker, Pokemon defender, String move) {
        //System.out.println("\n=== Battle Animation ===");
        System.out.println("\n" + attacker.getName() + " is attacking " + defender.getName() + "!");
        sleep(500);
        System.out.print(attacker.getName() + " prepares to attack");
        for (int i = 0; i < 3; i++) {
            sleep(500);
            System.out.print(".");
        }
        System.out.println();
    }
    
    public void displayBattleAnimationEnd(Pokemon attacker, Pokemon defender, String move) {
        //System.out.println("\n=== Battle Animation ===");
    	System.out.println("\n" + attacker.getName() + " uses " + move + "!");
        sleep(500);
        System.out.println(">>>>>>>>>>>>>>>>> BOOM! <<<<<<<<<<<<<<<<<");
        sleep(500);
    }

  
    public void displaySpecialMoveAnimation(Pokemon attacker, Pokemon defender) {
        System.out.println("\n=== Special Move Animation ===");
        System.out.println(attacker.getName() + " is preparing its special move!");

        System.out.print("Charging power");
        for (int i = 0; i < 3; i++) {
            sleep(500);
            System.out.print(".");
        }
        System.out.println();

        sleep(500);
        System.out.println(">>>>>>>>>>>>>>>>> SPECIAL BOOM! <<<<<<<<<<<<<<<<<");
        sleep(200);

    }
    
    public void displayCaptureAnimation(PokeBall pokeBall, Pokemon pokemon) {
        System.out.println("\n=== Capture Animation ===");
        System.out.println("You threw a " + pokeBall.getName() + " at " + pokemon.getName() + "!");

        for (int i = 0; i < 3; i++) {
            sleep(500);
            System.out.print("Shaking...");
            sleep(500);
            System.out.print(" *");
        }
        System.out.println();
        sleep(500);

        System.out.println("The ball wobbles...");
        sleep(1000);
        System.out.println("And...");
    }

    public void displayCaptureSuccess(Pokemon pokemon) {
        System.out.println("\n=== Capture Success ===");
        System.out.println("Congratulations! You successfully caught " + pokemon.getName() + "!");
    }

    public void displayCaptureFailure(Pokemon pokemon) {
        System.out.println("\n=== Capture Failed ===");
        System.out.println(pokemon.getName() + " escaped from the PokéBall!");
    }
    
    private static void sleep(int mili) {
		try {
            Thread.sleep(mili); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
	}
}
