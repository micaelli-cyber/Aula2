public class Cadrasto1 {

    Aluno aluno [] = new Aluno [5];

    public void cadrastrarAluno(Aluno a) {

        for (int cont=0;cont<aluno.length;cont++){
            if (aluno[cont]==null){
                aluno [cont]= a;
                break;
            }
        }  
        }
    }

    public aluno[]