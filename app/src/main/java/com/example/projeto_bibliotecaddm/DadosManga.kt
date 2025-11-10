package com.example.projeto_bibliotecaddm

object DadosManga {

    private val todosMangas = listOf(
        Manga("Naruto", "Shonen", "Masashi Kishimoto", "Ninja da Vila da Folha", R.drawable.naruto, R.drawable.naruto, R.drawable.naruto),
        Manga("Dragon Ball", "Shonen", "Akira Toriyama", "Lutas, esferas do dragão", R.drawable.dragon_ball, R.drawable.dragon_ball, R.drawable.dragon_ball),
        Manga("One Piece", "Shonen", "Eiichiro Oda", "Piratas em busca do One Piece", R.drawable.one_pice, R.drawable.one_pice, R.drawable.one_pice),
        Manga("Bleach", "Shonen", "Tite Kubo", "Vol 1", R.drawable.bleach, R.drawable.bleach, R.drawable.bleach),
        Manga("My Hero Academia", "Shonen", "Kohei Horikoshi", "Uma academia para futuros heróis. ", R.drawable.myhero, R.drawable.myhero, R.drawable.myhero),
        Manga("Attack on Titan", "Shonen", "Hajime Isayama", "Trama intensa, personagens complexos e ação cativante.", R.drawable.attack, R.drawable.attack, R.drawable.attack),
        Manga("Demon Slayer", "Shonen", "Koyoharu Gotouge", "Conta a história de Tanjiro Kamado, um jovem que se torna caçador de demónios para proteger sua irmã Nezuko", R.drawable.demon, R.drawable.demon, R.drawable.demon),
        Manga("Jujutsu Kaisen", "Shonen", "Gege Akutami", "É um mangá de ação e ficção sobrenatural que se passa num mundo onde as maldições, manifestações de emoções negativas, existem", R.drawable.jujutsu, R.drawable.jujutsu, R.drawable.jujutsu),
        Manga("Fullmetal Alchemist", "Shonen", "Hiromu Arakawa", "É uma das mais avançadas técnicas científicas conhecidas pelo homem, a história centra-se nos irmãos Edward Elric e Alphonse Elric", R.drawable.fullmetal, R.drawable.fullmetal, R.drawable.fullmetal),
        Manga("Hunter x Hunter", "Shonen", "Yoshihiro Togashi", "Gon Freecss, um garoto de 12 anos que pretende se tornar um Hunter, um caçador de tesouros, lugares perdidos", R.drawable.hunter, R.drawable.hunter, R.drawable.hunter),


        Manga("Fruits Basket", "Shoujo", "Natsuki Takaya", "É um mangá shōjo de romance, drama e comédia, com elementos sobrenaturais.", R.drawable.fruits, R.drawable.fruits, R.drawable.fruits),
        Manga("Ouran High School Host Club", "Shoujo", "Bisco Hatori", "Conta a história de Haruhi Fujioka, uma estudante com uma bolsa de estudos que se junta ao clube mais popular da escola, composto por seis jovens ricos", R.drawable.ouran, R.drawable.ouran, R.drawable.ouran),
        Manga("Nana", "Shoujo", "Ai Yazawa", "Duas mulheres que se mudam para Tóquio aos 20 anos, com a história focada na busca de Nana", R.drawable.nana, R.drawable.nana, R.drawable.nana),
        Manga("Skip Beat!", "Shoujo", "Yoshiki Nakamura", "A história segue Kyoko Mogami, uma jovem que decide entrar para o mundo do entretenimento e vingar-se do amigo de infância que a traiu", R.drawable.skip, R.drawable.skip, R.drawable.skip),
        Manga("Cardcaptor Sakura", "Shoujo", "CLAMP", "Uma garota de dez anos que liberta acidentalmente um conjunto de cartas mágicas chamadas Cartas Clow.", R.drawable.cardcaptor, R.drawable.cardcaptor, R.drawable.cardcaptor),
        Manga("Kimi ni Todoke", "Shoujo", "Karuho Shiina", "Conta a história de Sawako Kuronuma, uma adolescente incomummente temida por sua aparência e por rumores de que ela pode ver fantasmas", R.drawable.kimi, R.drawable.kimi, R.drawable.kimi),
        Manga("Ao Haru Ride", "Shoujo", " Io Sakisaka", "É um mangá shojo sobre Futaba Yoshioka, que busca redefinir sua vida no ensino médio", R.drawable.aoha, R.drawable.aoha, R.drawable.aoha),
        Manga("Lovely★Complex", "Shoujo", "Aya Nakahara", "É uma história que se passa entre um garoto e uma garota.", R.drawable.love, R.drawable.love, R.drawable.love),
        Manga("Sailor Moon", "Shoujo", "Naoko Takeuchi", "Usagi Tsukino , que descobre o poder dentro de si ao lado de seus amigos enquanto salvam o mundo da destruição", R.drawable.sailor, R.drawable.sailor, R.drawable.sailor),
        Manga("Yona of the Dawn", "Shoujo", "Mizuho Kusanagi", "Para proteger o seu reino em declínio e vingar a morte do seu pai. ", R.drawable.yona, R.drawable.yona, R.drawable.yona),



        Manga("Berserk", "Seinen", "Kentaro Miura", "Se passa num mundo de fantasia sombria inspirado na Europa medieval.", R.drawable.berserk, R.drawable.berserk, R.drawable.berserk),
        Manga("Monster ", "Seinen", "Naoki Urasawa", "Narra a história de Kenzo Tenma, um neurocirurgião japonês que se vê envolvido com Johan Liebert, um de seus pacientes que se revela um assassino psicopata", R.drawable.monster, R.drawable.monster, R.drawable.monster),
        Manga("Vagabond", "Seinen", "Kentaro Miura", "Retrata um relato ficcional da vida do espadachim japonês Musashi Miyamoto , baseado no romance Musashi de Eiji Yoshikawa", R.drawable.vagabond, R.drawable.vagabond, R.drawable.vagabond),
        Manga("Tokyo Ghoul", "Seinen", "Sui Ishida", "É um mangá que se passa num Tóquio onde os ghouls, criaturas que se alimentam de humanos, convivem em segredo com os humanos", R.drawable.tokyo, R.drawable.tokyo, R.drawable.tokyo),
        Manga("Vinland Saga", "Seinen", "Makoto Yukimura", "Contém uma mistura de fatos históricos, e personagens inventados em seu elenco.", R.drawable.vinland, R.drawable.vinland, R.drawable.vinland),
        Manga("Alice in Borderland", "Seinen", "Haro Aso", "Ryohei Arisu é transportado para um mundo paralelo onde precisa participar de jogos mortais para sobreviver.", R.drawable.alice_in_borderland, R.drawable.alice_in_borderland, R.drawable.alice_in_borderland),



        Manga("Nodame Cantabile", "Josei", "Tomoko Ninomiya", "É um exímio pianista, mas que tem o sonho de se tornar um regente.", R.drawable.nodame, R.drawable.nodame, R.drawable.nodame),
        Manga("Paradise Kiss", "Josei", "Ai Yazaw", "É um exímio pianista, mas que tem o sonho de se tornar um regente.", R.drawable.paradise, R.drawable.paradise, R.drawable.paradise),
        Manga("Honey and Clover", "Josei", "Chica Umino", "Segue a vida de cinco amigos que estudam em uma escola de artes, explorando a amizade,", R.drawable.honey, R.drawable.honey, R.drawable.honey),
        Manga("Kuragehime (Princess Jellyfish)", "Josei", "Akiko Higashimura", "A história acompanha Tsukimi Kurashita, uma jovem otaku apaixonada por águas-vivas", R.drawable.princess, R.drawable.princess, R.drawable.princess),



        Manga("Doraemon", "Kodomo", "Fujiko F. Fujio", "Conta a história de um gato robótico do século 22 que viaja no tempo para ajudar Nobita, um garoto desajeitado", R.drawable.doraemon, R.drawable.doraemon, R.drawable.doraemon),
        Manga("Pokémon Adventures", "Kodomo", " Hidenori Kusaka", "É um mangá inspirado nos jogos de Pokémon, sendo mais fiel aos mesmos.", R.drawable.pokemon, R.drawable.pokemon, R.drawable.pokemon),
        Manga("Yo-kai Watch", "Kodomo", "Noriyuki Konishi ", "Natham Adams era um estudante normal, que levava uma vida pacata até o dia em que acabou libertando um Yo-kai", R.drawable.yokai, R.drawable.yokai, R.drawable.yokai),
        Manga("Shugo Chara!", "Kodomo", "Peach-Pit", "Os personagens principais trabalham duro para proteger outras crianças e nunca desistem de seus sonhos", R.drawable.shugo, R.drawable.shugo, R.drawable.shugo),
        Manga("Hamtaro", "Kodomo", "Ritsuko Kawai", "O mangá foi criado e ilustrado por Ritsuko Kawai.", R.drawable.hamtaro, R.drawable.hamtaro, R.drawable.hamtaro),


        )

    fun filtrarPorCategoria(categoria: String): List<Manga> {
        return todosMangas.filter { it.genero.equals(categoria, ignoreCase = true) }
    }
}
