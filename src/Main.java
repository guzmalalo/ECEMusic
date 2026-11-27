
void main() {
    PlayList pcool= new PlayList("Pcool");

    Chanson c1 = new Chanson("Computer World", "Kraftwerk", 600);
    Chanson c2 = new Chanson("Black in black", "ACDC", 500);
    Chanson c3 = new Chanson("Creep", "RadioHead", 300);
    Chanson c4 = new Chanson("Computer World", "Kraftwerk", 600);
    Chanson c5 = new Chanson("Sleep","RadioHead", 500);

    pcool.ajouter(c1);
    pcool.ajouter(c2);
    pcool.ajouter(c3);
    pcool.ajouter(c5);


    System.out.println(pcool);

    // on cherche une chanson
    pcool.contient(c1);
    pcool.contient(c4);

    // afficher les artistes
    System.out.println(pcool.artistes());



}
