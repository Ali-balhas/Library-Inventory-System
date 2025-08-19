public enum UserAction {
    ADD_BOOK(new Action(1 , "Add Book")),
    REMOVE_BOOK(new Action( 2, "Remove Book")),
    UPDATE_BOOK(new Action(3 , "Update Book")),
    SEARCH_BOOK_BY_TITLE(new Action(4 , "Search by title")),
    SEARCH_BOOK_BY_AUTHOR(new Action(5 , "Search by author")),
    SEARCH_BOOK_BY_GENRE(new Action(6 , "Search by genre")),
    SORT_BOOKS(new Action(7 , "Sort books")),
    COUNT_BOOKS_BY_GENRE(new Action(8 , "Count by genre")),
    EXIT(new Action(9 , "Exit"));

    private final Action action ;

    UserAction(Action action) {
        this.action = action;
    }

    public Action getAction() {
        return action;
    }
}

record Action(int code , String message){}