import React, { useState } from 'react';
import { Container, TextField, Button, List, ListItem, ListItemText, IconButton } from '@mui/material';
import DeleteIcon from '@mui/icons-material/Delete';

function App() {
    const [wish, setWish] = useState('');
    const [wishes, setWishes] = useState([]);

    const addWish = () => {
        if (wish) {
            setWishes([...wishes, wish]);
            setWish('');
        }
    };

    const deleteWish = (index) => {
        const newWishes = wishes.filter((_, i) => i !== index);
        setWishes(newWishes);
    };

    return (
        <Container>
            <h1>Трекер желаний</h1>
            <TextField
                label="Введите желание"
                value={wish}
                onChange={(e) => setWish(e.target.value)}
                variant="outlined"
                fullWidth
                style={{ marginBottom: '16px' }}
            />
            <Button onClick={addWish} variant="contained" color="primary" style={{ marginBottom: '16px' }}>
                Добавить
            </Button>
            <List>
                {wishes.map((wish, index) => (
                    <ListItem key={index} secondaryAction={
                        <IconButton edge="end" aria-label="delete" onClick={() => deleteWish(index)}>
                            <DeleteIcon />
                        </IconButton>
                    }>
                        <ListItemText primary={wish} />
                    </ListItem>
                ))}
            </List>
        </Container>
    );
}

export default App; 