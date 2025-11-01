#!/bin/bash

# Function to create a user
create_user() {
    read -p "Enter username to create: " username
    if id "$username" &>/dev/null; then
        echo "User '$username' already exists."
    else
        sudo useradd "$username"
        echo "User '$username' created successfully."
    fi
}

# Function to update a user (e.g., change username)
update_user() {
    read -p "Enter current username: " old_username
    if id "$old_username" &>/dev/null; then
        read -p "Enter new username: " new_username
        sudo usermod -l "$new_username" "$old_username"
        echo "Username changed from '$old_username' to '$new_username'."
    else
        echo "User '$old_username' does not exist."
    fi
}

# Function to delete a user
delete_user() {
    read -p "Enter username to delete: " username
    if id "$username" &>/dev/null; then
        sudo userdel "$username"
        echo "User '$username' deleted successfully."
    else
        echo "User '$username' does not exist."
    fi
}

# Main menu
while true; do
    echo "Choose an option:"
    echo "1) Create User"
    echo "2) Update User"
    echo "3) Delete User"
    echo "4) Exit"
    read -p "Enter choice [1-4]: " choice

    case $choice in
        1) create_user ;;
        2) update_user ;;
        3) delete_user ;;
        4) echo "Exiting..."; break ;;
        *) echo "Invalid choice. Please select 1-4." ;;
    esac
done