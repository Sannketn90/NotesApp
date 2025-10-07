CREATE TABLE notes (
    note_id UUID PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    content TEXT,
    user_id UUID NOT NULL,
    CONSTRAINT fk_user_notes FOREIGN KEY (user_id) REFERENCES users (user_id) ON DELETE CASCADE
);
