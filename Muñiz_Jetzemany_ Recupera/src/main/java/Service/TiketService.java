package Service;

import Repository.Tiket.Tiket;
import Repository.Tiket.TiketRepository;
import Repository.Usuario.Usuario;

import java.util.List;

public class TiketService {

    private TiketRepository tiketRepository;
public TiketService (TiketRepository tiketRepository)

public List<TiketRepository> findAll(