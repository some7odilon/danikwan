ALTER TABLE club
    ADD COLUMN section_id uuid REFERENCES section(id);

CREATE INDEX idx_club_section ON club(section_id);
