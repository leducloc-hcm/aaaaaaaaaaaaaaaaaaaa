# Chat Group Manager - Android App

An Android mobile application developed in Java for managing chat groups and contacts, similar to Zalo's group chat functionality.

## Features

### Contact Management
- View all contacts in a scrollable list
- Add new contacts with:
  - Name (required)
  - Phone number (required)
  - Date of birth (optional)
- Each contact has a unique UUID
- Contacts are stored in SQLite database

### Group Management
- Create groups with custom names
- Select multiple contacts to add to a group
- View all created groups
- Many-to-many relationship: one contact can be in multiple groups, and one group can have multiple contacts

### User Interface
- **Contacts Activity**: 
  - Displays all contacts with RecyclerView
  - Options menu with "Create Group" and "View Groups" options
  - Floating Action Button to add new contacts
  - Each contact shows avatar (first letter of name), name, and phone number
  - Click on any contact to view details

- **Contact Details Activity**:
  - Displays contact information (name, phone, date of birth)
  - Shows which groups the contact belongs to
  - Edit contact information via toolbar menu
  - Delete contact with confirmation dialog

- **Create Group Activity**:
  - Text field to enter group name
  - List of all contacts with checkboxes for selection
  - Create button to finalize group creation

- **Groups Activity**:
  - Displays all created groups
  - Click on a group to view details

- **Group Details Activity**:
  - Displays group name at the top with large avatar
  - Shows member count
  - Lists all contacts in the group

## Technical Architecture

### Database Schema

#### Contacts Table
- `uuid` (TEXT, PRIMARY KEY)
- `name` (TEXT, NOT NULL)
- `phone_number` (TEXT, NOT NULL)
- `date_of_birth` (TEXT, NULLABLE)

#### Group Chats Table
- `uuid` (TEXT, PRIMARY KEY)
- `name` (TEXT, NOT NULL)
- `avatar` (TEXT, NULLABLE)

#### Contact-Group Junction Table
- `contact_uuid` (TEXT, FOREIGN KEY)
- `group_chat_uuid` (TEXT, FOREIGN KEY)
- Composite Primary Key: (contact_uuid, group_chat_uuid)

### Project Structure

```
app/src/main/java/com/example/prm_pe_se181673/
├── MainActivity.java                    # Entry point, redirects to ContactsActivity
├── ContactsActivity.java                # Main contacts screen with menu
├── ContactDetailsActivity.java          # View and edit contact details
├── CreateGroupActivity.java             # Group creation screen
├── GroupsActivity.java                  # View all groups
├── GroupDetailsActivity.java            # View group details and members
├── models/
│   ├── Contact.java                     # Contact model
│   ├── GroupChat.java                   # Group chat model
│   ├── ContactGroupCrossRef.java        # Junction table model
│   └── GroupWithContacts.java           # Helper model
├── database/
│   ├── DatabaseHelper.java              # SQLite database helper
│   ├── ContactDao.java                  # Contact data access object
│   ├── GroupChatDao.java                # Group chat data access object
│   └── ContactGroupDao.java             # Junction table operations
├── adapters/
│   ├── ContactAdapter.java              # RecyclerView adapter for contacts
│   ├── ContactSelectableAdapter.java    # Selectable contacts for group creation
│   └── GroupAdapter.java                # RecyclerView adapter for groups
└── utils/
    └── SampleDataPopulator.java         # Utility to populate sample data
```

### Key Components

#### 1. Database Layer
- **DatabaseHelper**: Singleton pattern for database instance management
- **DAO Classes**: Data Access Objects for CRUD operations
- **Foreign Key Constraints**: Enabled for referential integrity

#### 2. UI Layer
- **Material Design**: Uses Material Components for modern UI
- **RecyclerView**: Efficient list display with ViewHolder pattern
- **Popup Menu**: Integrated in Toolbar for navigation options

#### 3. Business Logic
- UUID generation for unique identifiers
- Transaction management for bulk inserts
- Cascade delete for maintaining data integrity

## Sample Data

The app comes with pre-populated sample data including:
- 6 sample contacts (John Doe, Jane Smith, Mike Johnson, Emily Davis, David Wilson, Sarah Brown)
- 3 sample groups (Family, Work Team, Friends)
- Pre-assigned group memberships

Sample data is automatically populated on first launch.

## Requirements

- **Minimum SDK**: API 30 (Android 11)
- **Target SDK**: API 35
- **Java Version**: 11
- **Build System**: Gradle with Kotlin DSL

## Dependencies

- AndroidX AppCompat
- Material Components
- RecyclerView
- ConstraintLayout

## Building and Running

1. Clone the repository
2. Open the project in Android Studio
3. Sync Gradle files
4. Run the app on an emulator or physical device (API 30+)

## Usage Flow

1. **Launch App**: Opens MainActivity which redirects to ContactsActivity
2. **View Contacts**: See all contacts in a scrollable list
3. **Add Contact**: Tap FAB (+) button, fill in contact details
4. **View Contact Details**:
   - Tap on any contact
   - See full contact information
   - View which groups they belong to
5. **Edit Contact**:
   - From Contact Details, tap edit icon (pencil) in toolbar
   - Modify name, phone, or date of birth
   - Save changes
6. **Delete Contact**:
   - From Contact Details, tap menu → Delete Contact
   - Confirm deletion
7. **Create Group**: 
   - Tap the menu icon (⋮) in toolbar
   - Select "Create Group"
   - Enter group name
   - Select contacts to add
   - Tap "Create Group" button
8. **View Groups**:
   - Tap the menu icon (⋮) in toolbar
   - Select "View Groups"
   - See all created groups
9. **View Group Details**:
   - From Groups list, tap any group
   - See group name, avatar, and member count
   - View all contacts in that group

## Future Enhancements

- Add/remove contacts from existing groups
- Edit group information
- Delete groups
- Group avatars with image picker
- Search functionality for contacts and groups
- Contact details view with group memberships
- Group details view with member list
- Material Design 3 theming

## License

This project is developed for educational purposes (PRM - Practical Research Mobile).

## Author

SE181673

# aaaaaaaaaaaaaaaaaaaa
