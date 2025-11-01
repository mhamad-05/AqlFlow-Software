package org.example.frontend.model;

import java.util.List;

public class Project {
    private final String id;
    private final String title;
    private final String owner;
    private final String status;
    private final String dueDate;
    private final int completion;
    private final String category;
    private final String description;
    private final List<String> tags;
    private final String heroImagePath;
    private final String iconGlyph;
    private final String accentColor;

    public Project(String id,
                   String title,
                   String owner,
                   String status,
                   String dueDate,
                   int completion,
                   String category,
                   String description,
                   List<String> tags,
                   String heroImagePath,
                   String iconGlyph,
                   String accentColor) {
        this.id = id;
        this.title = title;
        this.owner = owner;
        this.status = status;
        this.dueDate = dueDate;
        this.completion = completion;
        this.category = category;
        this.description = description;
        this.tags = tags;
        this.heroImagePath = heroImagePath;
        this.iconGlyph = iconGlyph;
        this.accentColor = accentColor;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getOwner() {
        return owner;
    }

    public String getStatus() {
        return status;
    }

    public String getDueDate() {
        return dueDate;
    }

    public int getCompletion() {
        return completion;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getHeroImagePath() {
        return heroImagePath;
    }

    public String getIconGlyph() {
        return iconGlyph;
    }

    public String getAccentColor() {
        return accentColor;
    }
}
