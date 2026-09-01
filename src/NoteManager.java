public class NoteManager {
    static Note[] notes = new Note[10];

    public static boolean addNote(String title, String content){
        for (int i = 0; i < notes.length; i++) {
            if (notes[i] == null) {
                notes[i] = new Note(title, content);
                return true;
            }
        }
        return false;
    }

    public static Note[] searchByKeyword(Note[] notes, String keyword) {
        int countByKeyword = 0;
        for (Note note : notes){
            if (note != null && (note.getTitle().toLowerCase().contains(keyword.toLowerCase()) || note.getContent().toLowerCase().contains(keyword.toLowerCase()))){
                countByKeyword++;
            }
        }
        Note[] searchNotes = new Note[countByKeyword];
        int count = 0;
        for (int i = 0; i < notes.length; i++){
            if (notes[i] != null && (notes[i].getTitle().toLowerCase().contains(keyword.toLowerCase()) || notes[i].getContent().toLowerCase().contains(keyword.toLowerCase()))){
                searchNotes[count++] = notes[i];
            }
        }
        return searchNotes;
    }

    public static boolean deleteNote(long id){
        int indexToDelete = -1;
        for (int i = 0; i < notes.length; i++) {
            if (notes[i] != null && notes[i].getId() == id){
                indexToDelete = i;
                break;
            }
        }
        if (indexToDelete == -1){
            return false;
        }
        for (int i = indexToDelete; i < notes.length - 1; i++) {
            notes[i] = notes[i + 1];
        }

        notes[notes.length - 1] = null;

        return true;
    }
}
