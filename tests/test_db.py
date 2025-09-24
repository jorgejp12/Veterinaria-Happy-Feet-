import pytest
from src.db_operations import insert_user, get_users

def test_insert_and_get_users():
    insert_user("Alice", "alice@example.com")
    users = get_users()
    assert any(user[1] == "Alice" for user in users)
